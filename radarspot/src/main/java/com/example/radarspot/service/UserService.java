package com.example.radarspot.service;

import com.example.radarspot.dto.UserDTO;
import com.example.radarspot.model.User;
import com.example.radarspot.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService implements CrudService<User, Long, UserDTO> {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserDTO create(UserDTO dto) {
        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword()) // In a real app, encrypt this!
                .build();
        user = userRepository.save(user);
        return mapToDTO(user);
    }

    @Override
    public UserDTO getOne(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return mapToDTO(user);
    }

    @Override
    public Page<UserDTO> getAll(Pageable pageable, String filter) {
        if (filter != null && !filter.isEmpty()) {
            return userRepository.findByNameContainingIgnoreCase(filter, pageable).map(this::mapToDTO);
        }
        return userRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    @Transactional
    public UserDTO update(Long id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user = userRepository.save(user);
        return mapToDTO(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }
}
