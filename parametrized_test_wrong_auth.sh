#!/bin/sh
[ -d .mvn ] || mvn wrapper:wrapper
./mvnw test -DsiteUrl=https://test-webapp.nntc.nnov.ru -DsiteLogin=user -DsitePassword=345 -DisHeadlessMode=true