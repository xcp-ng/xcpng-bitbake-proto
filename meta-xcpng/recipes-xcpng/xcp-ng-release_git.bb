inherit xcp-ng-rpm

SRCREV = "5f306228b34fd52d121be8beec27af87e59c8c13"
RPM_BRANCH = "gln/presets"

# do not pull xcp-ng-release
PACKAGE_NEEDS_BOOTSTRAP = "1"
DEPENDS = "branding-xcp-ng"
