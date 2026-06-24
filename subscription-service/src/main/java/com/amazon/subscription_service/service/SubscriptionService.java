package com.amazon.subscription_service.service;

import com.amazon.subscription_service.entity.Subscription;
import com.amazon.subscription_service.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionService {

    private final SubscriptionRepository repository;

    public SubscriptionService(SubscriptionRepository repository) {
        this.repository = repository;
    }

    public Subscription createSubscription(Subscription subscription) {
        return repository.save(subscription);
    }

    public List<Subscription> getAllSubscriptions() {
        return repository.findAll();
    }

    public Subscription getSubscription(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteSubscription(Long id) {
        repository.deleteById(id);
    }
}