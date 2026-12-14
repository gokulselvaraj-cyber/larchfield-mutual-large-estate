#!/bin/sh
# Runs the claims extract from a z/OS USS shell.
set -e
echo 'run_extract.sh: claims extract started'
submit "//'LARCH.CLAIMS.JCL(CLMEXTR)'"
