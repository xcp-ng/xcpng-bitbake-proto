inherit xcp-ng-rpm

SRCREV = "b0c2e03a4b96a2e271c64d9c771685e47024adbb"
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
xenserver-status-report \
"

# pulls qemu, not yet on aarch64
RDEPENDS:remove:aarch64 = "vncterm"
