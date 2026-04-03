Public Class Form3
    Private Sub Form3_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.nenrain
        Me.BackgroundImageLayout = ImageLayout.Stretch

        ' Khoa
        Dim khoaDien As TreeNode = tvKhoa.Nodes.Add("Khoa Điện - Điện tử")

        ' Bộ môn CNTT
        Dim cntt As TreeNode = khoaDien.Nodes.Add("Bộ Môn Công Nghệ Thông Tin")

        ' Lớp
        cntt.Nodes.Add("Lớp 17T1")
        cntt.Nodes.Add("Lớp 17T2")
        cntt.Nodes.Add("Lớp 17T3")
        cntt.Nodes.Add("Lớp 17T4")
        cntt.Nodes.Add("Lớp 17T5")

        ' Bộ môn khác
        khoaDien.Nodes.Add("Bộ Môn Điện Kỹ thuật")
        khoaDien.Nodes.Add("Bộ Môn Điện tử viễn thông")

        ' Khoa khác
        tvKhoa.Nodes.Add("Khoa Cơ")
        tvKhoa.Nodes.Add("Khoa Xây dựng")
        tvKhoa.Nodes.Add("Khoa Hóa")

        ' Khoa Cơ
        Dim khoaCo As TreeNode = tvKhoa.Nodes.Add("Khoa Cơ")
        khoaCo.Nodes.Add("Lớp C1")
        khoaCo.Nodes.Add("Lớp C2")

        ' Khoa Xây dựng
        Dim khoaXD As TreeNode = tvKhoa.Nodes.Add("Khoa Xây dựng")
        khoaXD.Nodes.Add("Lớp XD1")
        khoaXD.Nodes.Add("Lớp XD2")

        ' Khoa Hóa
        Dim khoaHoa As TreeNode = tvKhoa.Nodes.Add("Khoa Hóa")
        khoaHoa.Nodes.Add("Lớp H1")
        khoaHoa.Nodes.Add("Lớp H2")

        tvKhoa.ExpandAll()
    End Sub

    Private Sub tvKhoa_AfterSelect(sender As Object, e As TreeViewEventArgs) Handles tvKhoa.AfterSelect
        lstSinhVien.Items.Clear()

        Select Case e.Node.Text
             ' CNTT
            Case "Lớp 17T1"
                lstSinhVien.Items.Add("Hồ Việt Phúc")
                lstSinhVien.Items.Add("Hoàng Ngọc Thịnh")

            Case "Lớp 17T2"
                lstSinhVien.Items.Add("Nguyễn Văn A")

            Case "Lớp 17T3"
                lstSinhVien.Items.Add("Việt Hương Thảo")
                lstSinhVien.Items.Add("Hoàng Bảo Phúc")

            Case "Lớp 17T4"
                lstSinhVien.Items.Add("Lê Đại Nghĩa")
                lstSinhVien.Items.Add("Trương Tất Thắng")

    ' Khoa Cơ
            Case "Lớp C1"
                lstSinhVien.Items.Add("Cơ A")
                lstSinhVien.Items.Add("Cơ B")

            Case "Lớp C2"
                lstSinhVien.Items.Add("Cơ C")

    ' Xây dựng
            Case "Lớp XD1"
                lstSinhVien.Items.Add("XD A")

            Case "Lớp XD2"
                lstSinhVien.Items.Add("XD B")

    ' Hóa
            Case "Lớp H1"
                lstSinhVien.Items.Add("Hóa A")

            Case "Lớp H2"
                lstSinhVien.Items.Add("Hóa B")
        End Select
    End Sub
End Class