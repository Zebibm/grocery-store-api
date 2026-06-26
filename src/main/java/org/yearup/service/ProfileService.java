package org.yearup.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.repository.ProfileRepository;
import org.yearup.repository.UserRepository;

import java.util.Optional;

// ============================================================
// PROFILE SERVICE
// ============================================================
// Handles all business logic for user profile operations.
// Provides CRUD operations for profiles.
// Called by ProfileController.
// ============================================================
@Service
public class ProfileService
{
    @Autowired
    private final ProfileRepository profileRepository;

    // ============================================================
    // CONSTRUCTOR - Dependency Injection
    // ============================================================
    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    // ============================================================
    // GET PROFILE BY USER ID
    // ============================================================
    // Retrieves a user's profile by their user ID.
    // Returns Optional (may be empty if profile doesn't exist).
    // ============================================================
    public Optional<Profile> getProfile(int userId)
    {
        return profileRepository.findByUserId(userId);
    }

    // ============================================================
    // CREATE NEW PROFILE
    // ============================================================
    // Saves a new profile to the database.
    // Used when a new user registers.
    // ============================================================
    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    // ============================================================
    // UPDATE PROFILE
    // ============================================================
    // Updates an existing user profile.
    // Finds profile by user ID, updates all fields,
    // then saves it back to the database.
    // Returns null if profile not found.
    // ============================================================
    public Profile update(int id, Profile profile)
    {
        // Find existing profile or return null
        Optional<Profile> updateProfile = profileRepository.findByUserId(id);
        if (updateProfile.isEmpty())
        {
            return null;
        }

        // Get the profile to update
        Profile profileToUpdate = updateProfile.get();

        // Update all profile fields
        // profileToUpdate.setUserId(profile.getUserId()); // Not needed - ID is the lookup key
        profileToUpdate.setFirstName(profile.getFirstName());
        profileToUpdate.setLastName(profile.getLastName());
        profileToUpdate.setPhone(profile.getPhone());
        profileToUpdate.setEmail(profile.getEmail());
        profileToUpdate.setAddress(profile.getAddress());
        profileToUpdate.setCity(profile.getCity());
        profileToUpdate.setState(profile.getState());
        profileToUpdate.setZip(profile.getZip());

        // Save and return updated profile
        return profileRepository.save(profileToUpdate);
    }
}