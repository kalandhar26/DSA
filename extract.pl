local $/;
open F, "<", "/c/Users/babak/Downloads/DSA Problems.html" or die "open";
my $h = <F>; close F;
my @items;
my $pat = qr/\\n(#{2,4} [^\\\n]+|- \[[^\]]+\]\([^)]+\)[^\\\n]*)/;
while ($h =~ /$pat/g) {
    push @items, $1;
}
open O, ">", "/tmp/problems.txt" or die "out";
print O join("\n", @items);
close O;
print scalar(@items), " items\n";
