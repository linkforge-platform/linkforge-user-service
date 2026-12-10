package com.linkforge.linkforge_user_service.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message="Full name is required")
        @Size(
                min=2,max=100,message="Full Name must be between 2 and 100 characters"
        )
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid Email Address")
        @Size(max = 255, message = "Email cannot exceed 255 characters")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 12, max = 72, message = "Password must be between 12 and 72 characters")
        String password,

        @NotBlank(message = "Confirm password is required")
        String confirmPassword
) {
}
