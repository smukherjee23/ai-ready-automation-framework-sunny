pipeline {
  agent any

  parameters {
    choice(name: 'ENV', choices: ['local','qa','prod'], description: 'Environment config')
    choice(name: 'BROWSER', choices: ['chrome'], description: 'Browser')
    booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run headless')
    string(name: 'RETRY_COUNT', defaultValue: '0', description: 'Retries for flaky tests')
  }

  stages {
    stage('Checkout') {
      steps { checkout scm }
    }

    stage('Test') {
      steps {
        sh """
          mvn -q clean test \
            -Denv=${ENV} \
            -Dbrowser=${BROWSER} \
            -Dheadless=${HEADLESS} \
            -DretryCount=${RETRY_COUNT}
        """
      }
    }
  }

  post {
    always {
      archiveArtifacts artifacts: 'target/screenshots/*.png', allowEmptyArchive: true
      junit 'target/surefire-reports/testng-results.xml'
    }
  }
}
