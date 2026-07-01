package com.amazon.subscription_service.controller;

import com.amazon.subscription_service.entity.Subscription;
import com.amazon.subscription_service.service.SubscriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }
    //we can use autowired here instead


    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        return service.createSubscription(subscription);
    }

    @GetMapping
    public List<Subscription> getAll() {
        return service.getAllSubscriptions();
    }

    @GetMapping("/{id}")
    public Subscription getById(@PathVariable Long id) {
        return service.getSubscription(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteSubscription(id);
    }
    @PutMapping("/{id}")
    public Subscription update(@PathVariable long id,@RequestBody Subscription s){
        return service.update(id,s);

    }
    @PutMapping("/{id}/cancel")
    public Subscription cancelSubscription(@PathVariable Long id) {

        return service.cancelSubscription(id);

    }
    @PutMapping("/{id}/upgrade")
    public Subscription upgradeSubscription(@PathVariable Long id) {

        return service.upgradeSubscription(id);

    }
}