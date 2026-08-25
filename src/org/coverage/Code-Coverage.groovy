def call(){
    sh 'mvn test'

    jacoco(
        classPattern: '**/target/classes',
        sourcePattern: '**/src/main/java',
        execPattern: '**/target/jacoco.exec'
    )
}