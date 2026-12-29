Since champion UUIDs for fame tracking are hardcoded to League client, this app is version-locked and needs to be manually updated when arena season changes.

Before running, set these values at data/properties.json:
- apiKey (currently not used)
- lolPath

running from cmd

cli
```
.\gradlew.bat :cli:run
```

gui
```
.\gradlew.bat :gui:run
```