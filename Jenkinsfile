pipeline { 
 
    agent any 
 
    triggers { 
        githubPush() 
    } 
 
    tools { 
        jdk 'jdk17' 
        maven 'maven3' 
    } 
 
    stages { 
 
        stage('Checkout') { 
            steps { 
                git branch: 'main', 
                    url: 'https://github.com/vijaycp12/jenkins' 
            } 
        } 
 
        stage('Build') { 
            steps { 
                bat 'mvn clean compile' 
            } 
DEVOPS LABORATORY | EXPERIMENT 9 
Experiment 9 – SonarQube Static Code Analysis 
        } 
 
        stage('Unit Tests') { 
            steps { 
                bat 'mvn test' 
            } 
        } 
 
        stage('SonarQube Analysis') { 
            steps { 
                withSonarQubeEnv('SonarQube') { 
                    bat ''' 
                        mvn sonar:sonar ^ 
                        -Dsonar.projectKey=jenkins-maven-project ^ 
                        -Dsonar.projectName=Jenkins-Maven-Project 
                    ''' 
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
                bat 'mvn package' 
            } 
        } 
    } 
 
    post { 
 
        success { 
            echo 'CI pipeline completed successfully.' 
            echo 'SonarQube quality gate passed.' 
        } 
 
DEVOPS LABORATORY | EXPERIMENT 9 
Experiment 9 – SonarQube Static Code Analysis 
        failure { 
            echo 'CI pipeline failed. Check Console Output.' 
        } 
 
        always { 
            junit testResults: 'target/surefire-reports/*.xml', 
                allowEmptyResults: true 
 
            archiveArtifacts artifacts: 'target/*.jar', 
                allowEmptyArchive: true 
        } 
    } 
}