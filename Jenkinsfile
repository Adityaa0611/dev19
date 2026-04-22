pipeline{
    agent any
    stages{
        stage('Build Docker Image'){
            steps{
                bat 'docker build -t java-cal-app .'
            }
        }
        stage('Run Container'){
            steps{
                bat 'docker run java-cal-app'
            }

        }
    }
}