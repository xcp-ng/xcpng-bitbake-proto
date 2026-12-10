inherit xcp-ng-rpm

SRCREV = "90e4d80cba42ca0ab5a6e28f1eba53786ec24dcb"
RPM_BRANCH = "gln/presets"

# do not pull xcp-ng-release
PACKAGE_NEEDS_BOOTSTRAP = "1"
DEPENDS = "branding-xcp-ng"
