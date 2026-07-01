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
    public Subscription update(long id,Subscription S){
        Subscription temp=repository.findById(id).orElseThrow();
        temp.setUserName(S.getUserName());
        temp.setPlan(S.getPlan());
        temp.setPrice(S.getPrice());

        return repository.save(temp);
    }
    public Subscription cancelSubscription(Long id) {

        Subscription subscription =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Subscription not found"));

        subscription.setStatus("CANCELLED");

        return repository.save(subscription);
    }
    public Subscription upgradeSubscription(Long id) {

        Subscription subscription = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Subscription not found"));

        if (subscription.getPlan().equalsIgnoreCase("Basic")) {

            subscription.setPlan("Standard");
            subscription.setPrice(499.0);

        } else if (subscription.getPlan().equalsIgnoreCase("Standard")) {

            subscription.setPlan("Premium");
            subscription.setPrice(799.0);

        } else {

            throw new RuntimeException("Already on the highest plan.");

        }

        return repository.save(subscription);
    }

}