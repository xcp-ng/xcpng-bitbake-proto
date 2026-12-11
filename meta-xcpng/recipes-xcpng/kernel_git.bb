inherit xcp-ng-rpm

SRCREV = "c8f69148bd4c9b3cb305b59006e8b96110905763"
# FIXME why does kabichk with "required file not found"?
XCPNGDEV_BUILD_OPTS = " \
  --rpmbuild-opts='--without kabichk' \
"
