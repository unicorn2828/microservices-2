package com.iprody.service.impl;

import com.iprody.entity.IdempotencyKey;
import com.iprody.enums.IdempotencyKeyStatus;
import com.iprody.exception.IdempotencyKeyExistsException;
import com.iprody.repository.IdempotencyRepository;
import com.iprody.service.IdempotencyService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IdempotencyServiceImpl implements IdempotencyService {

    private final IdempotencyRepository repository;

    @Transactional
    @Override
    public void createPendingKey(String key) {
        // создаём новый ключ
        IdempotencyKey newKey = new IdempotencyKey(key, IdempotencyKeyStatus.PENDING);

        try {
            repository.save(newKey);
        } catch (DataIntegrityViolationException e) {
            throw new IdempotencyKeyExistsException("Key already exists", e);
        }
    }

    @Override
    public Optional<IdempotencyKey> getByKey(String key) {
        return repository.findById(key);
    }

    @Transactional
    @Override
    public void markAsCompleted(String key, String responseData, int statusCode) {

        IdempotencyKey keyEntity = getByKey(key).orElseThrow(() -> new EntityNotFoundException("Key not found"));

        keyEntity.setStatus(IdempotencyKeyStatus.COMPLETED);
        keyEntity.setStatusCode(statusCode);
        keyEntity.setResponse(responseData);

        repository.save(keyEntity);
    }

}
