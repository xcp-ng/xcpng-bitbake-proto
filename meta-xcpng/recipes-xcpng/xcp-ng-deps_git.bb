inherit xcp-ng-rpm

SRCREV = "2e9410ec68c9039163848637f41b150975af9d80"
RPM_BRANCH = "ydi/9"

RDEPENDS = " \
xcp-ng-release \
xcp-ng-config \
kernel \
blktap \
grub \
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
