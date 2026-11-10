inherit xcp-ng-rpm

SRCREV = "7e0e3b8366a94f41d21a5ae48c1768ecc74e223a"

RDEPENDS = " \
xcp-ng-release \
xcp-ng-config \
kernel \
blktap \
guest-templates-json \
varstored \
vncterm \
xapi \
xo-lite \
xsconsole \
xcp-ng-pv-tools \
xcp-ng-xapi-plugins \
xcp-featured \
"

# pulls qemu, not yet on aarch64
RDEPENDS:remove:aarch64 = "vncterm"
