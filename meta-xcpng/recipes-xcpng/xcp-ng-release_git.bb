inherit xcp-ng-rpm

SRCREV = "3d0a346cf778777e06d8bb302ed9f0a7f487d227"

# do not pull xcp-ng-release
PACKAGE_NEEDS_BOOTSTRAP = "1"
DEPENDS = "branding-xcp-ng"
