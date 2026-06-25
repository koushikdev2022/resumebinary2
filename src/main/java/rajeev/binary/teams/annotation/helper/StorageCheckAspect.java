package rajeev.binary.teams.annotation.helper;


import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import rajeev.binary.teams.config.JwtUserDetails;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Response;
import software.amazon.awssdk.services.s3.model.S3Object;

@Aspect
@Component
@RequiredArgsConstructor
public class StorageCheckAspect {

    private final S3Client s3Client;

    @Value("${aws.s3.bucketName}")
    private String bucketName;

    private static final long MAX_STORAGE_LIMIT = 10 * 1024 * 1024;

    @Before("@annotation(rajeev.binary.teams.annotation.CheckStorage)")
    public void checkUserStorageLimit(JoinPoint joinPoint) throws Throwable {
        MultipartFile file = null;
        JwtUserDetails user = null;
        for (Object arg : joinPoint.getArgs()) {
            if (arg instanceof MultipartFile) {
                file = (MultipartFile) arg;
            } else if (arg instanceof JwtUserDetails) {
                user = (JwtUserDetails) arg;
            }
        }
        if (user == null || file == null) {
            return;
        }
        String email = user.getEmail();
        long incomingFileSize = file.getSize();
        long currentlyUsedStorage = calculateS3FolderSize(email);
        if ((currentlyUsedStorage + incomingFileSize) > MAX_STORAGE_LIMIT) {
            throw new RuntimeException("Please update your storage. You have exceeded your 10 MB limit.");
        }
    }

    private long calculateS3FolderSize(String email) {
        String prefix = "uploads/" + email + "/";
        long totalSizeInBytes = 0;
        try {
            ListObjectsV2Request listObjectsRequest = ListObjectsV2Request.builder()
                    .bucket(bucketName)
                    .prefix(prefix)
                    .build();
            ListObjectsV2Response res = s3Client.listObjectsV2(listObjectsRequest);
            for (S3Object object : res.contents()) {
                totalSizeInBytes += object.size();
            }
        } catch (Exception e) {
            System.err.println("Error calculating S3 storage size for " + email + ": " + e.getMessage());
        }
        return totalSizeInBytes;
    }
}
