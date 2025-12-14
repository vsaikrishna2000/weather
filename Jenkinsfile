pipeline {
  agent any
  environment {
    WEATHER_API_KEY = credentials('weather-api-key')
  }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Frontend Test & Build') {
      agent { docker { image 'node:20-alpine' } }
      steps {
        dir('frontend') {
          sh 'npm ci'
          sh 'npm test -- --ci'
          sh 'npm run build'
        }
      }
    }
    stage('Backend Test & Coverage') {
      agent { docker { image 'maven:3.9.9-eclipse-temurin-21' } }
      steps {
        dir('backend') {
          sh 'mvn -q clean verify'
          archiveArtifacts artifacts: 'target/site/jacoco/**', allowEmptyArchive: true
        }
      }
    }
    stage('Docker Build') {
      steps {
        sh 'docker build -t weather-app:${BUILD_NUMBER} -f backend/Dockerfile .'
      }
    }
    stage('Deploy (Local)') {
      steps {
        sh 'docker rm -f weather-app || true'
        sh "docker run -d --name weather-app -p 8080:8080 -e WEATHER_API_KEY='${WEATHER_API_KEY}' weather-app:${BUILD_NUMBER}"
      }
    }
  }
  post { always { echo "Build: ${currentBuild.currentResult}" } }
}
