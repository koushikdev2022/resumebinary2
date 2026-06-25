package rajeev.binary.teams.fromImage.service;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FormImageService {
     private final S3Client s3Client;
     @Value("${aws.s3.bucketName}")
     private String bucketName;

    @Value("${aws.region:ap-south-1}")
    private String region;

     public String saveFile(MultipartFile file,String userEmail) throws IOException {
         if (file.isEmpty()) {
             throw new IllegalArgumentException("Cannot upload an empty file.");
         }
         String originalFilename = file.getOriginalFilename();
         String fileExtension = "";
         if (originalFilename != null && originalFilename.contains(".")) {
             fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
         }
         String uniqueS3FileName = UUID.randomUUID().toString() + fileExtension;
         String s3Key = "uploads/" + userEmail + "/" + uniqueS3FileName;

         PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                 .bucket(bucketName)
                 .key(s3Key)
                 .contentType(file.getContentType())
                 .build();
         s3Client.putObject(putObjectRequest,
                 RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

         return String.format("https://%s.s3.%s.amazonaws.com/%s", bucketName, region, s3Key);
     }
}
