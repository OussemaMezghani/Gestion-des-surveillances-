// fseg.informatique.GestionSurveillances.controller.AuthController

package fseg.informatique.GestionSurveillances.controller;

import fseg.informatique.GestionSurveillances.dto.LoginRequest;
import fseg.informatique.GestionSurveillances.dto.LoginResponse;
import fseg.informatique.GestionSurveillances.entity.Enseignant;
import fseg.informatique.GestionSurveillances.exception.BusinessException;
import fseg.informatique.GestionSurveillances.exception.ResourceNotFoundException;
import fseg.informatique.GestionSurveillances.service.EnseignantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final EnseignantService enseignantService;

    public AuthController(EnseignantService enseignantService) {
        this.enseignantService = enseignantService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Enseignant ens = enseignantService.login(
                    request.getEmail(),
                    request.getMotDePasse()
            );

            LoginResponse resp = new LoginResponse(
                    ens.getIdEnseignant(),
                    ens.getNom(),
                    ens.getPrenom(),
                    ens.getEmail()
            );

            return ResponseEntity.ok(resp);

        } catch (ResourceNotFoundException | BusinessException ex) {
            // email inconnu OU mot de passe faux → 401
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Email ou mot de passe incorrect");
        } catch (Exception ex) {
            ex.printStackTrace(); // utile pour voir la vraie erreur dans la console
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur interne du serveur");
        }
    }
}
