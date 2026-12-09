#!/bin/sh
set -e

# Quick and dirty check for recipes in need of an update
# Checks rev of ydi/9 if it exists, else of master

cd meta-xcpng/recipes-xcpng/

for f in *bb; do
    if ! grep -q "inherit xcp-ng-rpm" $f; then
        continue
    fi
    rev=$(grep "SRCREV =" $f | cut -d'"' -f2)
    p=${f%.bb}
    p=${p%_git}
    echo -n "$p ... "
    refline=$(git grep RPM_BRANCH "$f" || true)
    if [ -z "$refline" ]; then
        refname=master
    else
        refname=$(echo "$refline" | cut -d'"' -f2)
    fi
    while true; do
        ref=$(git ls-remote https://github.com/xcp-ng-rpms/$p refs/heads/$refname|cut -f1)
        if [ -z "$ref" ]; then
            echo -n "ERROR $refname not found! ... "
            # retry with master
            refname=master
            continue
        fi
        break
    done
    echo -n "$refname ... "
    if [ $rev = $ref ]; then
        echo uptodate
    else
        echo $ref
    fi
done
