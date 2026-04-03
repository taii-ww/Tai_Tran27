Public Class Form2
    Private Sub Form2_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.math
        Me.BackgroundImageLayout = ImageLayout.Stretch
        lvSinhVien.View = View.Details
        lvSinhVien.FullRowSelect = True
        lvSinhVien.GridLines = True
        lvSinhVien.Columns.Add("Số thứ tự", 100)
        lvSinhVien.Columns.Add("Họ và Tên", 150)
        lvSinhVien.Columns.Add("Mã Sinh viên", 150)
        lvSinhVien.Columns.Add("Quê quán", 120)
    End Sub

    Private Sub btnThem_Click(sender As Object, e As EventArgs) Handles btnThem.Click
        Dim item As New ListViewItem(txtSTT.Text)
        item.SubItems.Add(txtTen.Text)
        item.SubItems.Add(txtMaSV.Text)
        item.SubItems.Add(txtQue.Text)

        lvSinhVien.Items.Add(item)
    End Sub

    Private Sub lvSinhVien_SelectedIndexChanged(sender As Object, e As EventArgs) Handles lvSinhVien.SelectedIndexChanged
        If lvSinhVien.SelectedItems.Count > 0 Then
            Dim item = lvSinhVien.SelectedItems(0)

            txtSTT.Text = item.SubItems(0).Text
            txtTen.Text = item.SubItems(1).Text
            txtMaSV.Text = item.SubItems(2).Text
            txtQue.Text = item.SubItems(3).Text
        End If
    End Sub

    Private Sub btnXoa_Click(sender As Object, e As EventArgs) Handles btnXoa.Click
        If lvSinhVien.SelectedItems.Count > 0 Then
            lvSinhVien.Items.Remove(lvSinhVien.SelectedItems(0))
        End If
    End Sub

    Private Sub btnCapNhat_Click(sender As Object, e As EventArgs) Handles btnCapNhat.Click
        If lvSinhVien.SelectedItems.Count > 0 Then
            Dim index As Integer = lvSinhVien.SelectedItems(0).Index

            ' Xóa dòng cũ
            lvSinhVien.Items.RemoveAt(index)

            ' Thêm dòng mới
            Dim item As New ListViewItem(txtSTT.Text)
            item.SubItems.Add(txtTen.Text)
            item.SubItems.Add(txtMaSV.Text)
            item.SubItems.Add(txtQue.Text)

            lvSinhVien.Items.Insert(index, item)
        End If
    End Sub

End Class