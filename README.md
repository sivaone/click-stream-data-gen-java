# Sample Java Azure Function project to generate click steam events to azure event hub

Reference: https://learn.microsoft.com/en-us/azure/stream-analytics/quick-start-build-application

## Prerequisites

1. Maven installed on your system
2. Azure Functions Core Tools installed on your system
3. Azure Event Hubs namespace and connection string (for local development and deployment)
4. Azure storage simulator 'azurite' installed on your system (For local development and testing)
5. Azure Storage account for deployment
6. Azure Function App for deployment
7. Azure Function App Environment variable and Connection String for deployment

## Build, test and deploy

````
$ mvn clean package

# To run locally
$ mvn azure-functions:run

# To deploy to azure
$ mvn azure-functions:deploy
````

## Event json format

````
{
	"ip":"138.86.243.135",
	"userId":"user_213",
	"eventTime":"2026-04-05T20:27:48.104292300Z",
	"request":{
		"method":"GET",
		"uri":"/site/about_me.html",
		"protocol":"HTTP/1.1"
	},
	"response":{
		"code":200,
		"bytes":47155
	},
	"browser":"Firefox"
}
````

## Sample local.settings.json

````
{
  "IsEncrypted": false,
  "Values": {
    "AzureWebJobsStorage": "UseDevelopmentStorage=true",
    "FUNCTIONS_WORKER_RUNTIME": "java",
    "eventsPerMinute": "10",
    "eventHubName": "your-event-hub-name",
    "EVENTHUBCONNSTR_eventHubConnectionString": "Endpoint=your-event-hub-connection-string"
  }
}
````