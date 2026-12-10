#!/bin/sh
[ -d .mvn ] || mvn wrapper:wrapper
./mvnw test -DsiteUrl=https://test-webapp.nntc.nnov.ru -DsiteLogin=admin -DsitePassword=12345 -DisHeadlessMode=false