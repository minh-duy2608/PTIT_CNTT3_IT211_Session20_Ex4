package btvn.it211_ss20_ex4.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateResponse {

    private String message;

    private String certificateUrl;
}