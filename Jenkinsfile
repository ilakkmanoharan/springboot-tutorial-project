// Jenkinsfile (Declarative Pipeline Example)
// ------------------------------------------
// This file defines a CI/CD pipeline in Jenkins using the Declarative Pipeline syntax.
// Pipelines automate the process of building, testing, and deploying your project.

pipeline {

    // "agent" defines where the pipeline should run.
    // In this case, we specify that it should run inside a Docker container
    // with the Maven image (version 3.3.3).
    agent {
        docker {
            image 'maven:3.3.3'   // Use Maven for build & tests
        }
    }

    // Define environment variables that can be used throughout the pipeline.
    environment {
        APP_NAME = "my-app"      // Application name (used in Deploy stage)
        BUILD_ENV = "staging"    // Target environment (could be staging, prod, etc.)
    }

    // The pipeline consists of multiple "stages" that run in order.
    stages {

        // Stage 1: Checkout the source code
        stage('Checkout') {
            steps {
                // "checkout scm" means Jenkins will pull the source code from
                // the same SCM (GitHub, GitLab, etc.) configured in the job.
                checkout scm
            }
        }

        // Stage 2: Install dependencies
        stage('Dependencies') {
            steps {
                // If your project has a frontend (like React or Angular),
                // this will install Node.js dependencies.
                // If not, you can safely remove this line.
                sh 'npm install'
            }
        }

        // Stage 3: Build the project
        stage('Build') {
            steps {
                // Clean any previous builds and compile/package the project using Maven.
                // "mvn clean package" will generate a JAR/WAR file inside target/.
                sh 'mvn clean package'
            }
        }

        // Stage 4: Run Tests (in parallel)
        stage('Running tests in parallel mode') {
            parallel {
                // Sub-stage 4a: Unit Tests
                stage('Unit Test') {
                    steps {
                        // Run frontend unit tests (if defined in package.json).
                        // If backend-only, replace this with "mvn test".
                        sh 'npm run test:unit'
                    }
                }

                // Sub-stage 4b: Integration Tests
                stage('Integration Test') {
                    steps {
                        // Run integration tests (frontend or backend).
                        // Replace with "mvn verify" for backend integration tests.
                        sh 'npm run test:integration'
                    }
                }
            }
        }

        // Stage 5: Deploy application
        stage('Deploy') {
            steps {
                // For demonstration, we just "echo".
                // In real-world projects, you would deploy to staging/prod here.
                // e.g., scp files, run kubectl apply, or trigger Ansible scripts.
                echo "Deploying ${APP_NAME} to ${BUILD_ENV}"
            }
        }
    }

    // Post actions: run after the pipeline finishes (success or failure).
    post {
        success {
            // This block runs if the pipeline completes successfully.
            echo 'Pipeline completed successfully!'
        }
        failure {
            // This block runs if any stage fails.
            echo 'Pipeline failed!'
        }
    }
}

