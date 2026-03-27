Public Class Form3
    Private Sub Form3_Load(sender As Object, e As EventArgs) Handles MyBase.Load
        Me.BackgroundImage = My.Resources.nen4
        lstTrai.Items.Add("Lê Huỳnh Đức")
        lstTrai.Items.Add("Nguyễn Công Phượng")
        lstTrai.Items.Add("Nguyễn Hữu Thắng")
        lstTrai.Items.Add("Lê Công Vinh")
        lstTrai.Items.Add("Lương Xuân Trường")
    End Sub

    Private Sub btnQuaPhai_Click(sender As Object, e As EventArgs) Handles btnQuaPhai.Click
        If lstTrai.SelectedItem IsNot Nothing Then
            lstPhai.Items.Add(lstTrai.SelectedItem)
            lstTrai.Items.Remove(lstTrai.SelectedItem)
        End If
    End Sub

    Private Sub btnQuaTrai_Click(sender As Object, e As EventArgs) Handles btnQuaTrai.Click
        If lstPhai.SelectedItem IsNot Nothing Then
            lstTrai.Items.Add(lstPhai.SelectedItem)
            lstPhai.Items.Remove(lstPhai.SelectedItem)
        End If
    End Sub

    Private Sub btnQuaHetPhai_Click(sender As Object, e As EventArgs) Handles btnQuaHetPhai.Click
        For Each item In lstTrai.Items
            lstPhai.Items.Add(item)
        Next
        lstTrai.Items.Clear()
    End Sub

    Private Sub btnQuaHetTrai_Click(sender As Object, e As EventArgs) Handles btnQuaHetTrai.Click
        For Each item In lstPhai.Items
            lstTrai.Items.Add(item)
        Next
        lstPhai.Items.Clear()
    End Sub
End Class