package org.yearup.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;
import java.util.Optional;

// ============================================================
// PROFILE CONTROLLER
// ============================================================
// Manages user profile API endpoints.
// Base URL: /profile
// Allows users to view and update their own profile information.
// Requires authentication.
// ============================================================
@RestController
@RequestMapping("/profile")
@CrossOrigin
public class ProfileController
{
    private ProfileService profileService;
    private UserService userService;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    @Autowired
    public ProfileController(ProfileService profileService, UserService userService)
    {
        this.profileService = profileService;
        this.userService = userService;
    }

    // ============================================================
    // GET USER PROFILE
    // ============================================================
    // Endpoint: GET /profile
    // Returns the profile information for the logged-in user.
    // Requires authentication.
    // Returns 401 if not logged in.
    // Returns 404 if profile not found.
    // ============================================================
    @GetMapping
    public ResponseEntity<Profile> getProfile(Principal principal)
    {
        // Check if user is logged in
        if (principal == null)
        {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        // Get user ID from username
        int userId = userService.getByUserName(principal.getName()).getId();

        // Get profile from database
        Optional<Profile> profileOptional = profileService.getProfile(userId);

        // Return profile or 404 if not found
        if (profileOptional.isPresent())
        {
            return new ResponseEntity<>(profileOptional.get(), HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ============================================================
    // HELPER METHOD - Get Current User ID
    // ============================================================
    // Gets the user ID from the Principal object.
    // Used internally by other methods.
    // ============================================================
    private int currentUserId(Principal principal)
    {
        return userService.getByUserName(principal.getName()).getId();
    }

    // ============================================================
    // UPDATE USER PROFILE
    // ============================================================
    // Endpoint: PUT /profile
    // Updates the profile information for the logged-in user.
    // Requires authentication.
    // Returns 401 if not logged in.
    // Returns 404 if profile not found.
    // Returns updated profile on success.
    // ============================================================
    @PutMapping
    public ResponseEntity<Profile> updateProfile(@RequestBody @Valid Profile profile,
                                                 Principal principal)
    {
        // Check if user is logged in
        if (principal == null)
        {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        // Get user ID from username
        int userId = currentUserId(principal);

        // Update profile in database
        Profile updatedProfile = this.profileService.update(userId, profile);

        // Return updated profile or 404 if not found
        if (updatedProfile == null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(updatedProfile, HttpStatus.OK);
        }
    }
}