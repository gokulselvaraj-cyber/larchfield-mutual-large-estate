#!/bin/sh
# Warms the rate cache after a deploy.
echo 'warm-cache-1.sh: cache warm-up started'
java -cp /app/policy-service.jar com.larchfield.policy.tools.PolicyIndexRebuilder
