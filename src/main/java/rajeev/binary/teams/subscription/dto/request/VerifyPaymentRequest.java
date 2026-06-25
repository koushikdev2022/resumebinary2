package rajeev.binary.teams.subscription.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VerifyPaymentRequest {

    @NotBlank(message = "Razorpay payment id is required")
    private String razorpayPaymentId;

    @NotBlank(message = "Razorpay subscription id is required")
    private String razorpaySubscriptionId;

    @NotBlank(message = "Razorpay signature is required")
    private String razorpaySignature;
}
