inherit xcp-ng-rpm

SRCREV = "4ab2709a178d5e93dcd16dddb11e628f2a7a15b7"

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
