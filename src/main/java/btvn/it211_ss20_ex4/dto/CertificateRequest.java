package btvn.it211_ss20_ex4.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateRequest {

    private String studentName;

    private String courseTitle;
}