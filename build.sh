#!/usr/bin/env sh
set -eu

: "${INSTANCE_DIR:?Set INSTANCE_DIR to a Fabric 1.20.1 instance containing Exordium and Spell Engine}"

PROJECT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
CLASSES_DIR="$PROJECT_DIR/build/classes"
VERSION=$(sed -n 's/.*"version":[[:space:]]*"\([^"]*\)".*/\1/p' "$PROJECT_DIR/src/main/resources/fabric.mod.json")
MINECRAFT_JAR=
MIXIN_JAR=

for candidate in "$INSTANCE_DIR"/.fabric/remappedJars/minecraft-1.20.1-*/client-intermediary.jar; do
    if [ -f "$candidate" ]; then
        MINECRAFT_JAR=$candidate
        break
    fi
done

for candidate in "$INSTANCE_DIR"/../../libraries/net/fabricmc/sponge-mixin/*/sponge-mixin-*.jar; do
    if [ -f "$candidate" ]; then
        MIXIN_JAR=$candidate
        break
    fi
done

if [ -z "$MINECRAFT_JAR" ] || [ -z "$MIXIN_JAR" ]; then
    echo "Could not locate the intermediary Minecraft or Sponge Mixin jar under INSTANCE_DIR" >&2
    exit 1
fi

rm -rf "$CLASSES_DIR"
mkdir -p "$CLASSES_DIR" "$PROJECT_DIR/build/libs"

javac --release 17 -Xlint:all \
    -cp "$INSTANCE_DIR/mods/*:$INSTANCE_DIR/.fabric/processedMods/*:$MINECRAFT_JAR:$MIXIN_JAR" \
    -d "$CLASSES_DIR" \
    "$PROJECT_DIR"/src/main/java/dev/prominence/exordiumspellengine/*.java \
    "$PROJECT_DIR"/src/main/java/dev/prominence/exordiumspellengine/mixin/*.java

cp -R "$PROJECT_DIR"/src/main/resources/. "$CLASSES_DIR/"
cp "$PROJECT_DIR/LICENSE" "$CLASSES_DIR/LICENSE"
jar --create --file "$PROJECT_DIR/build/libs/exordium-spell-engine-$VERSION.jar" -C "$CLASSES_DIR" .

printf '%s\n' "Built build/libs/exordium-spell-engine-$VERSION.jar"
