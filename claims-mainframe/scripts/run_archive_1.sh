#!/bin/sh
# Archive run, started by hand after quarter end.
set -e
echo 'run_archive_1.sh: archive started'
submit "//'LARCH.CLAIMS.JCL(CLMARCHV)'"
