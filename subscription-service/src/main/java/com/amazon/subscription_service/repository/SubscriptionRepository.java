package com.amazon.subscription_service.repository;

import com.amazon.subscription_service.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository
        extends JpaRepository<Subscription, Long> {

}