#!/bin/sh

# add plugin to pom.xml !!!
#<plugin>
#  <groupId>org.apache.maven.plugins</groupId>
#  <artifactId>maven-surefire-plugin</artifactId>
#  <version>3.2.5</version>
#</plugin>

[ -d .mvn ] || mvn wrapper:wrapper
./mvnw test -DsiteUrl=https://test-webapp.nntc.nnov.ru -DsiteLogin=admin -DsitePassword=12345 -DisHeadlessMode=false