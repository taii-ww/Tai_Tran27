Public Class Form1
    Private Sub Button1_Click(sender As Object, e As EventArgs) Handles Button1.Click

    End Sub

    Private Sub Form1_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        cbMonHoc.Items.Add("Lập trình VB.NET")
        cbMonHoc.Items.Add("C#")
        cbMonHoc.Items.Add("Cơ sở dữ liệu")
        cbMonHoc.Items.Add("Mạng máy tính")
    End Sub

    Private Sub btnChon_Click(sender As Object, e As EventArgs) Handles btnChon.Click
        lbMonHoc.Items.Add(txtMonHoc.Text)
    End Sub

    Private Sub btnThemList_Click(sender As Object, e As EventArgs) Handles btnThemList.Click
        For Each item In cbMonHoc.Items
            lbMonHoc.Items.Add(item)
        Next
    End Sub

    Private Sub btnThem_Click(sender As Object, e As EventArgs) Handles btnThem.Click
        If cbMonHoc.SelectedItem IsNot Nothing Then
            lbMonHoc.Items.Add(cbMonHoc.SelectedItem.ToString())
        End If
    End Sub

    Private Sub btnXoa_Click(sender As Object, e As EventArgs) Handles btnXoa.Click
        If lbMonHoc.SelectedIndex <> -1 Then
            lbMonHoc.Items.RemoveAt(lbMonHoc.SelectedIndex)
        End If
    End Sub

    Private Sub btnHuy_Click(sender As Object, e As EventArgs) Handles btnHuy.Click
        txtMonHoc.Clear()
        cbMonHoc.SelectedIndex = -1
    End Sub

    Private Sub cbMonHoc_SelectedIndexChanged(sender As Object, e As EventArgs) Handles cbMonHoc.SelectedIndexChanged

    End Sub

    Private Sub Label7_Click(sender As Object, e As EventArgs) Handles Label7.Click

    End Sub

    Private Sub PictureBox2_Click(sender As Object, e As EventArgs) Handles PictureBox2.Click
        PictureBox1.Image = My.Resources.classic_rose_black_and_white_flower_logo_11049550__1_
    End Sub

    Private Sub PictureBox1_Click(sender As Object, e As EventArgs) Handles PictureBox1.Click
        PictureBox1.Image = My.Resources.LOGO
    End Sub
End Class
