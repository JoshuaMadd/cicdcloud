#!/bin/sh
set -eu

: "${BACKEND_URL:=http://backend:8080}"   # default for compose network

# Replace placeholder with env
sed "s|__BACKEND_URL__|$BACKEND_URL|g" /etc/nginx/templates/nginx.conf.template \
  > /etc/nginx/conf.d/default.conf

exec nginx -g 'daemon off;'
