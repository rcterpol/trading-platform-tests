def call() {
    sh 'docker run --rm team-skeleton'
    
    junit 'target/surefire-reports/*.xml'
}