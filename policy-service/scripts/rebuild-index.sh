#!/bin/sh
# Rebuilds the policy search index. Run by operations after a data fix.
echo 'rebuild-index.sh: policy index rebuild started'
java -cp /app/policy-service.jar com.larchfield.policy.tools.PolicyIndexRebuilder
