def call() {
    sh 'docker run --rm team-skeleton'
    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}