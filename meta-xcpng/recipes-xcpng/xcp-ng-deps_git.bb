inherit xcp-ng-rpm

SRCREV = "0de155b8f4bd313e063bad25d8f53d7ae386034a"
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
