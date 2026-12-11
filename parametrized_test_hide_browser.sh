#!/bin/sh
[ -d .mvn ] || mvn wrapper:wrapper
./mvnw test -siteUrl=https://test-webapp.nntc.nnov.ru -siteLogin=admin -sitePassword=12345 -isHeadlessMode=true