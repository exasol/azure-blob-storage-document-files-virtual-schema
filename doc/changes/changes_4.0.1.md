# Virtual Schema for Document Data in Files on Azure Blob Storage 4.0.1, released 2026-12-22

Code name: Fix Vulnerabilities in Dependencies

## Summary

This update fixes vulnerabilities in dependencies.

## Security

* `io.netty:netty-codec-http:4.2.19.Final`: [CVE-2026-147419](https://guide.sonatype.com/vulnerability/CVE-2026-147419) and [CVE-2026-147420](https://guide.sonatype.com/vulnerability/CVE-2026-147420) (HTTP request smuggling; CWE-444; 7.5 each); [CVE-2026-147426](https://guide.sonatype.com/vulnerability/CVE-2026-147426) (algorithmic complexity; CWE-407; 5.3); [CVE-2026-147427](https://guide.sonatype.com/vulnerability/CVE-2026-147427) (resource exhaustion; CWE-400; 5.3).
* `io.netty:netty-codec-http3:4.2.19.Final`: [CVE-2026-147403](https://guide.sonatype.com/vulnerability/CVE-2026-147403) (memory leak; CWE-401; 8.7); [CVE-2026-147408](https://guide.sonatype.com/vulnerability/CVE-2026-147408) (unlimited resource allocation; CWE-770; 5.3); [CVE-2026-147414](https://guide.sonatype.com/vulnerability/CVE-2026-147414) (resource exhaustion; CWE-400; 5.3); [CVE-2026-147415](https://guide.sonatype.com/vulnerability/CVE-2026-147415) (CWE-1176; 5.3; description unavailable); [CVE-2026-147430](https://guide.sonatype.com/vulnerability/CVE-2026-147430) (improper input validation; CWE-20; 7.5).
* `com.github.luben:zstd-jni:1.5.7-15`: [CVE-2026-150713](https://guide.sonatype.com/vulnerability/CVE-2026-150713) (use after free; CWE-416; 6.7); [CVE-2026-150714](https://guide.sonatype.com/vulnerability/CVE-2026-150714) (time-of-check to time-of-use race; CWE-367; 9.5); [CVE-2026-150715](https://guide.sonatype.com/vulnerability/CVE-2026-150715) (resource leak; CWE-772; 4.0); [CVE-2026-150716](https://guide.sonatype.com/vulnerability/CVE-2026-150716) (synchronization race; CWE-362; 6.7).
* `com.fasterxml.jackson.core:jackson-databind:2.22.4`: [CVE-2026-142546](https://guide.sonatype.com/vulnerability/CVE-2026-142546) (algorithmic complexity; CWE-407; 8.7); [CVE-2026-142548](https://guide.sonatype.com/vulnerability/CVE-2026-142548) (unexpected behavior; CWE-440; 5.6); [CVE-2026-150521](https://guide.sonatype.com/vulnerability/CVE-2026-150521) (untrusted data deserialization; CWE-502; 6.3).
* `io.netty:netty-codec-http2:4.2.19.Final`: [CVE-2026-147418](https://guide.sonatype.com/vulnerability/CVE-2026-147418) (resource exhaustion; CWE-400; 5.3); [CVE-2026-147423](https://guide.sonatype.com/vulnerability/CVE-2026-147423) (externally controlled format string; CWE-134; 7.5); [CVE-2026-147431](https://guide.sonatype.com/vulnerability/CVE-2026-147431) (improper input validation; CWE-20; 7.5).
* `org.eclipse.yasson:yasson:3.0.5` (test): [CVE-2026-137408](https://guide.sonatype.com/vulnerability/CVE-2026-137408) (resource exhaustion; CWE-400; 8.7).
* `commons-codec:commons-codec:1.19.0` (test): [CVE-2026-119078](https://guide.sonatype.com/vulnerability/CVE-2026-119078) (CWE-1068, CWE-684; 6.9; description unavailable).
* `io.netty:netty-codec-classes-quic:4.2.19.Final`: [CVE-2026-147412](https://guide.sonatype.com/vulnerability/CVE-2026-147412) (memory leak; CWE-401; 5.3); [CVE-2026-147422](https://guide.sonatype.com/vulnerability/CVE-2026-147422) (synchronization race; CWE-362; 5.9).
* `io.netty:netty-resolver-dns:4.2.19.Final`: [CVE-2026-147417](https://guide.sonatype.com/vulnerability/CVE-2026-147417) (insufficient randomness; CWE-330; 4.3).
* `com.fasterxml.jackson.core:jackson-core:2.22.4`: [CVE-2026-142547](https://guide.sonatype.com/vulnerability/CVE-2026-142547) (algorithmic complexity; CWE-407; 8.7).
* `io.netty:netty-transport-classes-kqueue:4.2.19.Final` (runtime): [CVE-2026-147406](https://guide.sonatype.com/vulnerability/CVE-2026-147406) and [CVE-2026-147410](https://guide.sonatype.com/vulnerability/CVE-2026-147410) (file descriptor leaks; CWE-775; 7.5 each).
* `io.netty:netty-buffer:4.2.19.Final`: [CVE-2026-147409](https://guide.sonatype.com/vulnerability/CVE-2026-147409) (synchronization race; CWE-362; 7.0); [CVE-2026-147413](https://guide.sonatype.com/vulnerability/CVE-2026-147413) and [CVE-2026-147416](https://guide.sonatype.com/vulnerability/CVE-2026-147416) (out-of-bounds reads; CWE-125; 5.9 each); [CVE-2026-147424](https://guide.sonatype.com/vulnerability/CVE-2026-147424) (out-of-bounds write; CWE-787; 7.5).
* `io.netty:netty-handler:4.2.19.Final`: [CVE-2026-147404](https://guide.sonatype.com/vulnerability/CVE-2026-147404) (inefficient regular expression; CWE-1333; 2.3); [CVE-2026-147405](https://guide.sonatype.com/vulnerability/CVE-2026-147405) (resource exhaustion; CWE-400; 5.3); [CVE-2026-147407](https://guide.sonatype.com/vulnerability/CVE-2026-147407) (improper certificate validation; CWE-295; 7.4); [CVE-2026-147429](https://guide.sonatype.com/vulnerability/CVE-2026-147429) (improper authentication; CWE-287; 9.1).

## Dependency Updates

### Compile Dependency Updates

* Updated `com.azure:azure-storage-blob:12.36.0` to `12.37.3`
* Updated `com.exasol:virtual-schema-common-document-files:10.0.1` to `10.0.2`

### Test Dependency Updates

* Updated `com.exasol:hamcrest-resultset-matcher:1.7.4` to `1.7.6`
* Updated `com.exasol:test-db-builder-java:4.0.3` to `5.0.0`
* Updated `com.exasol:udf-debugging-java:0.6.22` to `1.0.0`
* Updated `com.exasol:virtual-schema-common-document-files:10.0.1` to `10.0.2`
* Removed `org.junit.jupiter:junit-jupiter-params:6.1.3`
* Added `org.junit.jupiter:junit-jupiter:6.1.3`
* Updated `org.mockito:mockito-core:5.24.0` to `5.25.0`

### Plugin Dependency Updates

* Added `com.diffplug.spotless:spotless-maven-plugin:3.12.0`
* Updated `com.exasol:project-keeper-maven-plugin:5.8.2` to `5.9.0`
* Updated `io.github.git-commit-id:git-commit-id-maven-plugin:10.0.1` to `10.0.2`
* Updated `org.apache.maven.plugins:maven-enforcer-plugin:3.6.3` to `3.7.0`
* Updated `org.codehaus.mojo:flatten-maven-plugin:1.8.0` to `1.10.1`
* Updated `org.codehaus.mojo:versions-maven-plugin:2.23.0` to `2.26.0`
* Updated `org.sonarsource.scanner.maven:sonar-maven-plugin:5.8.0.7211` to `5.9.0.7382`
