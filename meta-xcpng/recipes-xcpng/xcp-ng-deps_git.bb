inherit xcp-ng-rpm

SRCREV = "fafb1321f1547650cd1565fd9d335b444a65fdd5"

RDEPENDS = " \
xcp-ng-release \
xcp-ng-config \
kernel \
blktap \
guest-templates-json \
kexec-tools \
varstored \
vcputune \
vncterm \
xapi \
xo-lite \
xsconsole \
xcp-ng-pv-tools \
xcp-ng-xapi-plugins \
xcp-featured \
xen-crashdump-analyser \
"

# pulls qemu, not yet on aarch64
RDEPENDS:remove:aarch64 = "vncterm"
