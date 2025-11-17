package ma.abdellah_el_moutaouakil.keynoteservice;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class KeynoteRestController {
    @GetMapping("/auth")
    @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('USER')")
    Authentication authentication(Authentication authentication) {
        return authentication;
    }
}
