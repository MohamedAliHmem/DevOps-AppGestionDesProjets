pipeline {
    agent any

    environment {
        SONAR_HOST_URL = 'http://192.168.33.10:9000'
        SONAR_TOKEN = credentials('sonarqube-token')
        DB_TEST_URL = 'jdbc:mysql://127.0.0.1:3306/test_db?createDatabaseIfNotExist=true'
    }

    stages {
        stage('GIT') {
            steps {
                git branch: 'main', url: 'https://github.com/MohamedAliHmem/DevOps-AppGestionDesProjets.git'
            }
        }

        stage('Build') {
            steps {
                dir('backend') {
                    sh "chmod +x mvnw && ./mvnw clean compile -Dspring.datasource.url=\"${DB_TEST_URL}\""
                }
            }
        }

        stage('Tests') {
            steps {
                dir('backend') {
                    sh "./mvnw test jacoco:report -Dspring.datasource.url=\"${DB_TEST_URL}\""
                }
            }
        }

        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube-Server') {
                        sh """
                            ./mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
                              -Dspring.datasource.url="${DB_TEST_URL}" \
                              -Dsonar.projectKey=spring-boot-atelier5 \
                              -Dsonar.host.url=${SONAR_HOST_URL} \
                              -Dsonar.token=${SONAR_TOKEN} \
                              -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                        """
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') {
                    sh './mvnw package -DskipTests'
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'backend/target/surefire-reports/*.xml'
        }
    }
}
