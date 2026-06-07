package btvn.it211_ss20_ex4.client;

import btvn.it211_ss20_ex4.dto.CertificateRequest;
import btvn.it211_ss20_ex4.dto.CertificateResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
        name = "certificate-client",
        url = "${certificate.api.url}"
)
public interface CertificateClient {

    @PostMapping("/certificates")
    CertificateResponse createCertificate(CertificateRequest request);
}