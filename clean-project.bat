@echo off
echo Nettoyage du projet...
if exist target rmdir /s /q target
if exist .idea rmdir /s /q .idea
if exist .settings rmdir /s /q .settings
if exist .classpath del /q .classpath
if exist .project del /q .project
echo Projet nettoye!
pause

