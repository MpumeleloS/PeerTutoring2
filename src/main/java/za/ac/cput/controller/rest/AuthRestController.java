package za.ac.cput.controller.rest;
/* AuthRestController.java
 * REST controller for authentication endpoints
 * Author: Mpumelelo Sithole (230526934)
 */
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class AuthRestController {

    @GetMapping("/login")
    public ResponseEntity<String> login(Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).body("Not authenticated");
        return ResponseEntity.ok("Logged in as: " + authentication.getName());
    }
}

