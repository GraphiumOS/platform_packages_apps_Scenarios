#!/bin/bash


AUTOMATION_DIR=~/android/grapheneos-17/packages/apps/Automation
SCENARIO_DIR=~/AndroidStudioProjects/Scenarios/app/src/main

rm -rf $AUTOMATION_DIR/res
rm -rf $AUTOMATION_DIR/src/java

cp -r $SCENARIO_DIR/res $AUTOMATION_DIR/
cp -r $SCENARIO_DIR/java $AUTOMATION_DIR/src/


rm -rf $AUTOMATION_DIR/src/java/android


