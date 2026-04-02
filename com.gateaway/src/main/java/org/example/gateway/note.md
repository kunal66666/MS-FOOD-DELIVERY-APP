# ============================================================
#                    API GATEWAY CONFIG
# ============================================================
# API Gateway is the single entry point for all services.
# It routes incoming requests to appropriate microservices.
#
# A Route = Predicate + Filters + URI (Destination)
#
# Predicate  → Condition to match request
# Filters    → Modify request/response
# URI        → Where request is forwarded
# ============================================================

spring:
application:
name: api-gateway

cloud:
gateway:

      # ======================================================
      # ROUTES CONFIGURATION
      # ======================================================
      routes:

        # ------------------------------------------------------
        # FOOD SERVICE ROUTE
        # ------------------------------------------------------
        - id: food-service

          # Destination Service (via Eureka Load Balancer)
          uri: lb://FOOD-SERVICE

          # -------------------------
          # 1️⃣ PREDICATE
          # -------------------------
          # Predicate = Condition
          # If request path starts with /food/
          # Then route to FOOD-SERVICE
          #
          # Equivalent Logic:
          # if (request.path.startsWith("/food/")) {
          #     forward to FOOD-SERVICE
          # }
          predicates:
            - Path=/food/**

          # -------------------------
          # 2️⃣ FILTERS
          # -------------------------
          # Filters run AFTER predicate matches.
          # They modify request before sending to backend.
          filters:

            # StripPrefix=1
            # Removes first part of path (/food)
            #
            # Example:
            # Incoming request:
            #   http://localhost:9095/food/api/v1/items
            #
            # After StripPrefix=1:
            #   http://localhost:9092/api/v1/items
            #
            # Backend Controller:
            #   @RequestMapping("/api/v1/items")
            #
            # ✅ Works perfectly
            #
            # ❌ If removed:
            #   Forwarded as:
            #   http://localhost:9092/food/api/v1/items
            #   → Will fail (mapping mismatch)
            - StripPrefix=1


        # ------------------------------------------------------
        # RESTAURENT SERVICE ROUTE
        # ------------------------------------------------------
        - id: restaurent-service
          uri: lb://RESTAURENT-SERVICE

          predicates:
            - Path=/restaurent/**

          filters:
            - StripPrefix=1


      # ======================================================
      # DISCOVERY LOCATOR
      # ======================================================
      # If enabled=true:
      # Gateway automatically creates routes for all services
      # registered in Eureka.
      #
      # Example:
      # SERVICE NAME: ORDER-SERVICE
      # Auto route:
      #   /order-service/**
      #
      # Currently disabled → manual routes only.
      discovery:
        locator:
          enabled: false
          lower-case-service-id: false


# ============================================================
# SERVER PORT
# ============================================================
server:
port: 9095


# ============================================================
# EUREKA CLIENT CONFIG
# ============================================================
eureka:
client:
service-url:
defaultZone: http://localhost:8761/eureka/
register-with-eureka: true
fetch-registry: true


# ============================================================
# ACTUATOR & MANAGEMENT
# ============================================================
management:
endpoints:
web:
exposure:
include: "*"   # Expose all actuator endpoints
endpoint:
gateway:
enabled: true   # Enables /actuator/gateway endpoint
info:
env:
enabled: true


# ============================================================
# APPLICATION INFO
# ============================================================
info:
app:
name: "API Gateway"
description: "This is API Gateway for common entry point"
version: "1.0.0"


# ============================================================
# LOGGING CONFIG (FOR DEBUGGING ROUTES)
# ============================================================
logging:
level:
org.springframework.cloud.gateway: DEBUG
reactor.netty.http.client: DEBUG



# ============================================================
# OPTIONAL: USING RewritePath INSTEAD OF StripPrefix
# ============================================================
# You can use RewritePath for advanced URL modification.
#
# Example 1: Same as StripPrefix
#
# filters:
#   - RewritePath=/food/(?<segment>.*), /${segment}
#
# Example:
#   /food/api/v1/items
# becomes:
#   /api/v1/items
#
#
# Example 2: Change API Version
#
# filters:
#   - RewritePath=/food/(?<segment>.*), /api/v2/${segment}
#
#   /food/items
# becomes:
#   /api/v2/items
#
# RewritePath is more powerful because:
#   ✔ Can change structure
#   ✔ Can change API version
#   ✔ Can map different patterns
#
# StripPrefix is simpler and cleaner for basic prefix removal.
# ============================================================
