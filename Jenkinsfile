
pipeline {
    agent any

    options {
        disableConcurrentBuilds()
        timestamps()
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Recuperation du code source'
                checkout scm
            }
        }

        stage('Validation') {
            steps {
                echo 'Verification de Docker Compose'
                sh 'docker compose -p devops-appgestiondesprojets config -q'
            }
        }

        stage('Build Backend et Frontend') {
            steps {
                echo 'Construction des images Docker'
                sh 'docker compose -p devops-appgestiondesprojets build'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploiement de l application'
                sh 'docker compose -p devops-appgestiondesprojets up -d --remove-orphans'
            }
        }

        stage('Verification') {
            steps {
                echo 'Verification des conteneurs'
                sh 'docker compose -p devops-appgestiondesprojets ps'
            }
        }
    }

    post {
        success {
            echo 'CI/CD termine avec succes !'
        }

        failure {
            echo 'Echec de la pipeline CI/CD.'
        }
    }
}

